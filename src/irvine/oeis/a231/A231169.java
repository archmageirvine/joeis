package irvine.oeis.a231;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;
import irvine.util.string.English;

/**
 * A231169 Triangle read by rows: T[i,j] = number of (distinct) letters which the English names of i and j have in common; j=0,...,i ; i=0,1,2,...
 * @author Gregory Morse
 */
public class A231169 extends LambdaTriangle {

  /**
   * Set of letters in an American English cardinal.
   * @param n number to spell
   * @return bit mask with bit 0 for a through bit 25 for z
   */
  public static int mask(final int n) {
    return English.SINGLETON.toRawText(n).chars().reduce(0, (m, c) -> m | (1 << (c - 'a')));
  }

  /** Construct the sequence. */
  public A231169() {
    super(0, (n, k) -> Z.valueOf(Integer.bitCount(mask(n) & mask(k))));
  }
}

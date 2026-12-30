package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A281191 Number of holes in the (American) English name of n (as printed in lower case).
 * @author Gregory Morse
 */
public class A281191 extends LambdaSequence {

  /** Construct the sequence. */
  public A281191() {
    super(0, n -> Z.valueOf(English.SINGLETON.toRawText(Math.toIntExact(n)).chars().map(c -> c == 'g' ? 2 : "abdeopq".indexOf(c) >= 0 ? 1 : 0).sum()));
  }
}

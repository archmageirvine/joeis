package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.French;

/**
 * A167507 Number of letters in the French spelling of the number n, not counting hyphens and spaces.
 * @author Gregory Morse
 */
public class A167507 extends LambdaSequence {

  /**
   * French cardinal without spaces or hyphens.
   * @param n number to spell
   * @return the letters of the name
   */
  public static String letters(final int n) {
    // Vingt loses its plural before mille, but not before million.
    final String name = French.SINGLETON.toRawText(n).replace("vingtsmille", "vingtmille");
    final int millions = n / 1000000;
    return millions > 1 && millions % 100 == 0 ? name.replace("centmillion", "centsmillion") : name;
  }

  /** Construct the sequence. */
  public A167507() {
    super(0, n -> Z.valueOf(letters(Math.toIntExact(n)).length()));
  }
}

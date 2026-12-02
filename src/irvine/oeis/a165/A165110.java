package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165110 a(n) = image of n under the base-9 Kaprekar map n -&gt; (n with digits sorted into descending order) - (n with digits sorted into ascending order).
 * @author Gregory Morse
 */
public class A165110 extends LambdaSequence {

  /** Construct the sequence. */
  public A165110() {
    super(0, n -> Functions.DIGIT_SORT_DESCENDING.z(9, Z.valueOf(n)).subtract(Functions.DIGIT_SORT_ASCENDING.z(9, Z.valueOf(n))));
  }
}

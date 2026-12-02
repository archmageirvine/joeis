package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165071 a(n) = image of n under the base-7 Kaprekar map n -&gt; (n with digits sorted into descending order) - (n with digits sorted into ascending order).
 * @author Gregory Morse
 */
public class A165071 extends LambdaSequence {

  /** Construct the sequence. */
  public A165071() {
    super(0, n -> Functions.DIGIT_SORT_DESCENDING.z(7, Z.valueOf(n)).subtract(Functions.DIGIT_SORT_ASCENDING.z(7, Z.valueOf(n))));
  }
}

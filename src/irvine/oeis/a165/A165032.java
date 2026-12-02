package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165032 a(n) = image of n under the base-5 Kaprekar map n -&gt; (n with digits sorted into descending order) - (n with digits sorted into ascending order).
 * @author Gregory Morse
 */
public class A165032 extends LambdaSequence {

  /** Construct the sequence. */
  public A165032() {
    super(0, n -> Functions.DIGIT_SORT_DESCENDING.z(5, Z.valueOf(n)).subtract(Functions.DIGIT_SORT_ASCENDING.z(5, Z.valueOf(n))));
  }
}

package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165051 a(n) = image of n under the base-6 Kaprekar map n -&gt; (n with digits sorted into descending order) - (n with digits sorted into ascending order).
 * @author Gregory Morse
 */
public class A165051 extends LambdaSequence {

  /** Construct the sequence. */
  public A165051() {
    super(0, n -> Functions.DIGIT_SORT_DESCENDING.z(6, Z.valueOf(n)).subtract(Functions.DIGIT_SORT_ASCENDING.z(6, Z.valueOf(n))));
  }
}

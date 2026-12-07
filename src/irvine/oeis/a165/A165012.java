package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165012 a(n) = image of n under the base-4 Kaprekar map n -&gt; (n with digits sorted into descending order) - (n with digits sorted into ascending order).
 * @author Gregory Morse
 */
public class A165012 extends LambdaSequence {

  /** Construct the sequence. */
  public A165012() {
    super(0, n -> Functions.DIGIT_SORT_DESCENDING.z(4, Z.valueOf(n)).subtract(Functions.DIGIT_SORT_ASCENDING.z(4, Z.valueOf(n))));
  }
}

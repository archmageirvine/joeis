package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A164884 a(n) = image of n under the base-2 Kaprekar map n -&gt; (n with digits sorted into descending order) - (n with digits sorted into ascending order).
 * @author Gregory Morse
 */
public class A164884 extends LambdaSequence {

  /** Construct the sequence. */
  public A164884() {
    super(0, n -> Functions.DIGIT_SORT_DESCENDING.z(2, Z.valueOf(n)).subtract(Functions.DIGIT_SORT_ASCENDING.z(2, Z.valueOf(n))));
  }
}

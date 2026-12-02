package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A164993 a(n) = image of n under the base-3 Kaprekar map n -&gt; (n with digits sorted into descending order) - (n with digits sorted into ascending order).
 * @author Gregory Morse
 */
public class A164993 extends LambdaSequence {

  /** Construct the sequence. */
  public A164993() {
    super(0, n -> Functions.DIGIT_SORT_DESCENDING.z(3, Z.valueOf(n)).subtract(Functions.DIGIT_SORT_ASCENDING.z(3, Z.valueOf(n))));
  }
}

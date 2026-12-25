package irvine.oeis.a212;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A212419 Size of the equivalence class of S_n containing the identity permutation under transformations of positionally adjacent elements of the form abc &lt;--&gt; acb &lt;--&gt; bac &lt;--&gt; cba, where a&lt;b&lt;c.
 * @author Gregory Morse
 */
public class A212419 extends LambdaSequence {

  /** Construct the sequence. */
  public A212419() {
    super(0, n -> n < 3 ? Z.ONE : Functions.FACTORIAL.z(n).subtract(Functions.CATALAN.z((n - 1) / 2)).subtract(Functions.CATALAN.z(n / 2)));
  }
}

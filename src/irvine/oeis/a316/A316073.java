package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InverseWeighTransform;

/**
 * A316073 a(n) is the n-th term of the inverse Weigh transform of j-&gt; n^(j-1).
 * @author Gregory Morse
 */
public class A316073 extends LambdaSequence {

  /** Construct the sequence. */
  public A316073() {
    super(1, n -> new InverseWeighTransform(new LambdaSequence(1, k -> Z.valueOf(n).pow(k - 1))).skip(n - 1).next());
  }
}

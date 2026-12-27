package irvine.oeis.a295;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DirichletProductTransform;

/**
 * A295636 Write 2 - Zeta(s) in the form Product_{n &gt; 1}(1 - a(n)/n^s).
 * @author Gregory Morse
 */
public class A295636 extends DirichletProductTransform {

  /** Construct the sequence. */
  public A295636() {
    super(new LambdaSequence(2, n -> Z.NEG_ONE), true);
  }
}

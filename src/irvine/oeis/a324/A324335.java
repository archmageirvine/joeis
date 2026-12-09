package irvine.oeis.a324;

import irvine.oeis.MultiplicativeSequence;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324335 a(n) = A323363(A005940(1+n)), where A005940 is the Doudna sequence and A323363 is the Dirichlet inverse of Dedekind's psi.
 * of Dedekind's psi.
 * @author Gregory Morse
 */
public class A324335 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324335() {
    super(0, new A005940(), new MultiplicativeSequence(1, (p, e) -> p.add(1).multiply((e & 1) == 0 ? 1 : -1))::a);
  }
}

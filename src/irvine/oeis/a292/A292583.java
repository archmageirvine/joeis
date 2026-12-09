package irvine.oeis.a292;

import irvine.oeis.a278.A278222;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292583 Restricted growth sequence transform of A278222(A292383(n)); a filter related to runs of numbers of the form 4k+3 encountered on trajectories of A005940-tree.
 * form 4k+3 encountered on trajectories of A005940-tree.
 * @author Gregory Morse
 */
public class A292583 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A292583() {
    super(1, new SimpleTransformSequence(new A292383(), new A278222()::a));
  }
}

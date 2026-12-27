package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.UnionSequence;
import irvine.oeis.a003.A003038;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A001066 Dimensions (sorted, with duplicates removed) of real simple Lie algebras.
 * @author Gregory Morse
 */
public class A001066 extends UnionSequence {

  /** Construct the sequence. */
  public A001066() {
    super(1, new A003038(), new SimpleTransformSequence(1, new A003038(), Z::multiply2));
  }
}

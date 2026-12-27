package irvine.oeis.a302;

import irvine.factor.factor.FermiDirac;
import irvine.oeis.a282.A282291;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A302853 Suspected permutation of nonnegative integers: a(n) = A052331(A282291(1+n)).
 * @author Gregory Morse
 */
public class A302853 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A302853() {
    super(0, new A282291(), FermiDirac::encode);
  }
}

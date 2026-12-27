package irvine.oeis.a304;

import irvine.factor.factor.FermiDirac;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A304533 Suspected permutation of nonnegative integers: a(n) = A052331(A304531(1+n)).
 * @author Gregory Morse
 */
public class A304533 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A304533() {
    super(0, new A304531(), FermiDirac::encode);
  }
}

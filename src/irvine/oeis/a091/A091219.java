package irvine.oeis.a091;

import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A091219 Moebius-analog for the domain GF(2)[X]: a(n)=0 if A091221(n)!=A091222(n) (i.e., if the polynomial is not squarefree), otherwise (-1)^A091222(n).
 * squarefree), otherwise (-1)^A091222(n).
 * @author Gregory Morse
 */
public class A091219 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A091219() {
    super(1, new A000027(), BinaryPolynomialTransforms::mobius);
  }
}

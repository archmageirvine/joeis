package irvine.oeis.a302;

import irvine.factor.factor.FermiDirac;
import irvine.math.z.Z;
import irvine.oeis.a223.A223491;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A302785 Index of the largest Fermi-Dirac factor of n, a(1) = 0 by convention: a(n) = A302778(A223491(n)).
 * @author Gregory Morse
 */
public class A302785 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A302785() {
    super(1, new A223491(), v -> Z.valueOf(FermiDirac.count(v)));
  }
}

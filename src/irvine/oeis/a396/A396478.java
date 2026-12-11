package irvine.oeis.a396;

import irvine.math.function.Functions;
import irvine.math.group.TotientPreimages;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A396478 Numbers k such that psi(k) has primitive roots (i.e., is in A033948), where psi = A002322.
 * @author Gregory Morse
 */
public class A396478 extends FilterSequence {

  /** Construct the sequence. */
  public A396478() {
    super(1, new A000027(), n -> TotientPreimages.hasGenerator(Functions.CARMICHAEL_LAMBDA.z(n)));
  }
}

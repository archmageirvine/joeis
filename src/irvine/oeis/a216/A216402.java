package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.prime.CongruenceForm;

/**
 * A216402 Least prime p such that p = n (mod 59).
 * @author Georg Fischer, Gregory Morse
 */
public class A216402 extends FiniteSequence {

  /** Construct the sequence. */
  public A216402() {
    super(1, FINITE, new Z[0]);
    for (int r = 1; r < 59; ++r) {
      add(new CongruenceForm(59, 0, r).next());
    }
  }
}

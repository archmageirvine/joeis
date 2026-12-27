package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a003.A003173;

/**
 * A357177 Prime indices of the Heegner numbers (A003173).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A357177 extends FiniteSequence {

  /** Construct the sequence. */
  public A357177() {
    super(1, FINITE, new int[0]);
    final A003173 heegner = new A003173();
    Z h;
    while ((h = heegner.next()) != null) {
      add(Functions.PRIME_PI.z(h));
    }
  }
}

package irvine.oeis.a199;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a003.A003173;

/**
 * A199743 Rounded near-integers (exp(Pi*sqrt(h)) - 744)^(1/3) where h is A003173(n+3) (Heegner numbers of the form 4p-1 where p is prime).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A199743 extends FiniteSequence {

  /** Construct the sequence. */
  public A199743() {
    super(1, FINITE, new int[0]);
    final A003173 heegner = new A003173();
    for (int k = 4; k <= heegner.size(); ++k) {
      add(CR.valueOf(heegner.a(k)).sqrt().multiply(CR.PI).exp().subtract(744).pow(new Q(1, 3)).round());
    }
  }
}

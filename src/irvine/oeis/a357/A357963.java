package irvine.oeis.a357;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A357963 a(1)=1, a(2)=2. Thereafter, if there are prime divisors p of a(n-1) which do not divide a(n-2), a(n) is the least novel multiple of any such p. Otherwise a(n) is the least novel multiple of the squarefree kernel of a(n-1). See comments.
 * @author Gregory Morse
 */
public class A357963 extends LeastUnusedMultipleSequence {

  protected A357963(final int initial) {
    super(initial);
  }

  protected Z better(final Z a, final Z b) {
    return a.min(b);
  }

  protected Z choose(final Z a, final Z b) {
    Z best = null;
    for (final Z p : Jaguar.factor(a).toZArray()) {
      if (!b.mod(p).isZero()) {
        final Z t = multiple(p);
        best = best == null ? t : better(best, t);
      }
    }
    return best == null ? multiple(Functions.RAD.z(a)) : best;
  }

  /** Construct the sequence. */
  public A357963() {
    this(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return choose(j, i);
  }
}

package irvine.oeis.a280;

import java.util.function.Function;

import irvine.math.cr.CR;
import irvine.math.cr.Convergents;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A280323 Number of years of lunisolar cycles.
 * @author Georg Fischer, Gregory Morse
 */
public class A280323 extends FiniteSequence {

  static final Z YEAR = Z.valueOf(365242190);
  static final Z MONTH = Z.valueOf(29530589);

  A280323(final Function<Q, Z> output) {
    super(1, FINITE, new Z[0]);
    final Convergents cf = new Convergents(CR.valueOf(new Q(YEAR, MONTH)));
    for (int k = 0; k < 8; ++k) {
      add(output.apply(cf.next()));
    }
  }

  /** Construct the sequence. */
  public A280323() {
    this(Q::den);
  }
}

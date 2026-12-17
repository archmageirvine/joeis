package irvine.oeis.a056;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a063.A063260;

/**
 * A056150 Number of combinations for each possible sum when throwing 3 (normal) dice.
 * @author Georg Fischer, Gregory Morse
 */
public class A056150 extends FiniteSequence {

  protected A056150(final int dice) {
    super(dice, FINITE, new Z[0]);
    final A063260 sums = new A063260();
    for (int n = 0; n < dice * (5 * dice - 3) / 2; ++n) {
      sums.next();
    }
    for (int k = 0; k <= 5 * dice; ++k) {
      add(sums.next());
    }
  }

  /** Construct the sequence. */
  public A056150() {
    this(3);
  }
}

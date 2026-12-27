package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a258.A258068;

/**
 * A171829 Nonnegative integers that can be made by using six sixes (6 6's) and the four basic operators {+, -, *, /}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A171829 extends FiniteSequence {

  /** Construct the sequence. */
  public A171829() {
    super(1, FINITE, new Z[0]);
    final A258068 expressions = new A258068(6) { };
    Z t;
    while ((t = expressions.next()) != null) {
      add(t);
    }
  }
}

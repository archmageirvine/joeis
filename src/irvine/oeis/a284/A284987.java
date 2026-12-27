package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A284987 Juggler sequence starting at 37.
 * @author Georg Fischer, Gregory Morse
 */
public class A284987 extends FiniteSequence {

  /** Construct the sequence. */
  public A284987() {
    super(0, FINITE, new Z[0]);
    Z t = Z.valueOf(37);
    add(t);
    while (!Z.ONE.equals(t)) {
      t = (t.isEven() ? t : t.pow(3)).sqrt();
      add(t);
    }
  }
}

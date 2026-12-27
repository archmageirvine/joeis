package irvine.oeis.a062;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a000.A000086;
import irvine.oeis.a000.A000089;
import irvine.oeis.a091.A091401;

/**
 * A062002 Gamma_0(n) has genus 0 and does not contain any elliptic elements.
 * @author Georg Fischer, Gregory Morse
 */
public class A062002 extends FiniteSequence {

  /** Construct the sequence. */
  public A062002() {
    super(1, FINITE, new Z[0]);
    final A091401 levels = new A091401();
    final A000089 order2 = new A000089();
    final A000086 order3 = new A000086();
    Z level = levels.next();
    for (int n = 1; level != null; ++n) {
      final Z elliptic = order2.next().add(order3.next());
      if (level.intValue() == n) {
        if (elliptic.isZero()) {
          add(level);
        }
        level = levels.next();
      }
    }
  }
}

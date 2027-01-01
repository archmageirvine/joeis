package irvine.oeis.a393;

import irvine.math.cr.Zeta;
import irvine.oeis.a154.A154945;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393651 Decimal expansion of (1/zeta(2)) * Sum_{p prime} 1/(p^2-1).
 * @author Gregory Morse
 */
public class A393651 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393651() {
    super(0, new A154945().getCR().divide(Zeta.zeta(2)));
  }
}

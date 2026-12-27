package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A233384 Positive integer solutions (x, y, z), with x &lt;= y &lt;= z, to the equation x*y*z = x + y + z + 2.
 * @author Georg Fischer, Gregory Morse
 */
public class A233384 extends FiniteSequence {

  /** Construct the sequence. */
  public A233384() {
    super(1, FINITE, new Z[0]);
    // For x <= y <= z, (xy - 1)y <= x + y + 2, hence x <= 2.
    for (int x = 1; x <= 2; ++x) {
      for (int y = Math.max(x, 2); (x * y - 1) * y <= x + y + 2; ++y) {
        if ((x + y + 2) % (x * y - 1) == 0) {
          add(Z.valueOf(x));
          add(Z.valueOf(y));
          add(Z.valueOf((x + y + 2) / (x * y - 1)));
        }
      }
    }
  }
}

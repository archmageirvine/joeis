package irvine.oeis.a329;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A329469 Perfectly cyclic numbers: numbers k such that the iterations of the mapping x -&gt; f(x) = x^2 + c (mod k), starting at x = f(c), is purely periodic for all 0 &lt;= c &lt;= k.
 * @author Georg Fischer, Gregory Morse
 */
public class A329469 extends FiniteSequence {

  /** Construct the sequence. */
  public A329469() {
    super(1, FINITE, new Z[0]);
    // Fletcher and Smith: the moduli are precisely the divisors of 2^3 * 3^2 * 5^2.
    for (final Z d : Jaguar.factor(8 * 9 * 25).divisorsSorted()) {
      add(d);
    }
  }
}

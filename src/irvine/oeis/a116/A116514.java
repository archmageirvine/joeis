package irvine.oeis.a116;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A116514
 * @author Gregory Morse
 */
public class A116514 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A116514() {
    super(1, new A000040(), p -> Z.TWO.equals(p) ? Z.ONE : p.subtract(QuadraticFibonacci.discriminantSymbol(1, p)).divide(QuadraticFibonacci.primeRank(1, p)));
  }
}

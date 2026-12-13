package irvine.oeis.a253;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253246 Pisano period of A006190 to mod prime(n).
 * @author Gregory Morse
 */
public class A253246 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253246() {
    super(1, new A000040(), p -> QuadraticFibonacci.period(3, p));
  }
}

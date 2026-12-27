package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.oeis.a293.A293514;

/**
 * A327167 a(n) = Product_{d|A276086(n), d&gt;1} A008578(1+A286561(n,d)), where A286561(n,d) gives the highest exponent of d dividing n.
 * @author Gregory Morse
 */
public class A327167 extends A293514 {

  /** Construct the sequence. */
  public A327167() {
    super(Functions.PRIMORIAL_BASE_EXP::z, 0);
  }
}

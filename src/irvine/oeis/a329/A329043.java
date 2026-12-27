package irvine.oeis.a329;

import irvine.oeis.a122.A122111;
import irvine.oeis.a293.A293514;

/**
 * A329043 a(n) = Product_{d|A122111(n), d&gt;1} A008578(1+A286561(n,d)), where A286561(n,d) gives the exponent of the highest power of d dividing n.
 * @author Gregory Morse
 */
public class A329043 extends A293514 {

  /** Construct the sequence. */
  public A329043() {
    super(new A122111()::a, 0);
  }
}

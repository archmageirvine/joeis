package irvine.oeis.a389;

import java.util.function.Function;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a373.A373744;

/**
 * A389710 Triangle read by rows: numerators of the almost-Riordan array ( (3*x - 2 - 2*sqrt(1 - x))/(-x^2 + 5*x - 2 + 2*(x - 1)*sqrt(1 - x)) | 4/(2*(1 - x)*sqrt(1 - x) + x^2 - 5*x + 2), (8 - 4*x - 8*sqrt(1 - x))/x ).
 * @author Gregory Morse
 */
public class A389710 extends A373744 {

  protected A389710(final Function<Q, Z> extract) {
    super("(2-3*x+2*sqrt(1-x))/(x^2-5*x+2+2*(1-x)*sqrt(1-x))", "4/(2*(1-x)*sqrt(1-x)+x^2-5*x+2)",
      "4*x/(2-x+2*sqrt(1-x))", extract);
  }

  /** Construct the sequence. */
  public A389710() {
    this(Q::num);
  }
}

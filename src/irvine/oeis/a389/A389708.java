package irvine.oeis.a389;

import java.util.function.Function;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a373.A373744;

/**
 * A389708 Triangle read by rows: numerators of the almost-Riordan array ( (1 - x + sqrt(1 - 2*x))/(1 - 2*x + (1 - x)*sqrt(1 - 2*x)) | 2/(1 - 2*x + (1 - x)*sqrt(1 - 2*x)), 2*(1 - x - sqrt(1 - 2*x))/x ).
 * @author Gregory Morse
 */
public class A389708 extends A373744 {

  protected A389708(final Function<Q, Z> extract) {
    super("(1-x+sqrt(1-2*x))/(1-2*x+(1-x)*sqrt(1-2*x))", "2/(1-2*x+(1-x)*sqrt(1-2*x))",
      "2*x/(1-x+sqrt(1-2*x))", extract);
  }

  /** Construct the sequence. */
  public A389708() {
    this(Q::num);
  }
}

package irvine.oeis.a231;

import irvine.oeis.Combiner;
import irvine.oeis.a219.A219655;
import irvine.oeis.a219.A219666;

/**
 * A231724 a(n) = the difference between the n-th node of the infinite trunk of the factorial beanstalk (A219666(n)) and the greatest integer (A219655(n)) which is as many A219651-iteration steps distanced from the root (zero); a(n) = A219655(n) - A219666(n).
 * @author Gregory Morse
 */
public class A231724 extends Combiner {

  /** Construct the sequence. */
  public A231724() {
    super(0, new A219655(), new A219666(), SUBTRACT);
  }
}

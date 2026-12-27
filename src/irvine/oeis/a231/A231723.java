package irvine.oeis.a231;

import irvine.oeis.Combiner;
import irvine.oeis.a219.A219653;
import irvine.oeis.a219.A219666;

/**
 * A231723 a(n) = the difference between the n-th node of the infinite trunk of the factorial beanstalk (A219666(n)) and the smallest integer (A219653(n)) which is as many A219651-iteration steps distanced from the root (zero); a(n) = A219666(n) - A219653(n).
 * @author Gregory Morse
 */
public class A231723 extends Combiner {

  /** Construct the sequence. */
  public A231723() {
    super(0, new A219666(), new A219653(), SUBTRACT);
  }
}

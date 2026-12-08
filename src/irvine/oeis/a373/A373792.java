package irvine.oeis.a373;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A373792 a(n) = A373390(k-1) - A373390(k), where k is the index of prime(n) in A373390.
 * @author Gregory Morse
 */
public class A373792 extends PairTransformSequence {

  /** Construct the sequence. */
  public A373792() {
    super(1, new A373790(), new A000040(), (n, a, p) -> a.subtract(p));
  }
}

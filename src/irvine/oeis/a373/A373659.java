package irvine.oeis.a373;

import irvine.oeis.a050.A050446;
import irvine.oeis.triangle.CentralTermSequence;

/**
 * A373659 a(n) = A050446(n, n) = A050447(n, n).
 * @author Gregory Morse
 */
public class A373659 extends CentralTermSequence {

  /** Construct the sequence. */
  public A373659() {
    super(0, new A050446());
  }
}

package irvine.oeis.a347;

import irvine.oeis.Combiner;
import irvine.oeis.a074.A074829;
import irvine.oeis.a108.A108617;

/**
 * A347584 Triangle formed by Pascal's rule, except that the n-th row begins and ends with the n-th Lucas number.
 * @author Gregory Morse
 */
public class A347584 extends Combiner {

  /** Construct the sequence. */
  public A347584() {
    super(0, new A074829(), new A108617(), (u, v) -> u.multiply(2).subtract(v));
  }
}

package irvine.oeis.a253;

import irvine.oeis.a122.A122111;
import irvine.oeis.a252.A252752;
import irvine.oeis.transform.PrimeShiftPermutation;

/**
 * A253562 Inverse permutation to A253561: a(n) = A252752(A122111(n)).
 * @author Gregory Morse
 */
public class A253562 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A253562() {
    super(new A122111(), new A252752());
  }
}

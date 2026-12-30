package irvine.oeis.a181;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000796;
import irvine.oeis.a001.A001622;

/**
 * A181184 | (n-th digit of Pi) - (n-th digit of phi (golden ratio)) |.
 * @author Gregory Morse
 */
public class A181184 extends Combiner {

  /** Construct the sequence. */
  public A181184() {
    super(0, new A000796(), new A001622(), (x, y) -> x.subtract(y).abs());
  }
}

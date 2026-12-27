package irvine.oeis.a207;

/**
 * A207650 Squares that can be written as a sum of 3 distinct nonzero squares in 3 or more ways.
 * @author Gregory Morse
 */
public class A207650 extends A207638 {

  /** Construct the sequence. */
  public A207650() {
    super(k -> k == 3);
  }
}

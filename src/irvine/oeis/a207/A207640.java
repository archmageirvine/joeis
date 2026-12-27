package irvine.oeis.a207;

/**
 * A207640 Squares that can be written as a sum of 3 distinct nonzero squares in exactly two ways.
 * @author Gregory Morse
 */
public class A207640 extends A207638 {

  /** Construct the sequence. */
  public A207640() {
    super(k -> k == 2);
  }
}

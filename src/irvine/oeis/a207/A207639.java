package irvine.oeis.a207;

/**
 * A207639 Squares that can be written as a sum of 3 distinct nonzero squares in more than one way.
 * @author Gregory Morse
 */
public class A207639 extends A207638 {

  /** Construct the sequence. */
  public A207639() {
    super(k -> k >= 2);
  }
}

package irvine.oeis.a328;

/**
 * A328434 Number of inversion sequences of length n avoiding the consecutive patterns 101, 102, 201, and 210.
 * @author Gregory Morse
 */
public class A328434 extends A328429 {

  /** Construct the sequence. */
  public A328434() {
    super(0, -1, (x, i) -> i > x ? 1 : 0, (x, i) -> x >= 0 && !i.equals(x) ? 1 : 0);
  }
}

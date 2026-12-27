package irvine.oeis.a005;

/**
 * A005501 Number of unrooted triangulations of a pentagon with n internal nodes.
 * @author Gregory Morse
 */
public class A005501 extends A005500 {

  /** Construct the sequence. */
  public A005501() {
    super(2, -1, new A005506());
  }
}

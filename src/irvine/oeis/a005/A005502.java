package irvine.oeis.a005;

/**
 * A005502 Number of unrooted triangulations of a hexagon with n internal nodes.
 * @author Gregory Morse
 */
public class A005502 extends A005500 {

  /** Construct the sequence. */
  public A005502() {
    super(3, -1, new A005507());
  }
}

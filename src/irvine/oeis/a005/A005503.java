package irvine.oeis.a005;

/**
 * A005503 Number of unrooted triangulations of a disk with one internal node and n+3 nodes on the boundary.
 * @author Gregory Morse
 */
public class A005503 extends A005500 {

  /** Construct the sequence. */
  public A005503() {
    super(-1, 1, new A005508());
  }
}

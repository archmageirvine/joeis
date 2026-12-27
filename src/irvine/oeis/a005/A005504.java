package irvine.oeis.a005;

/**
 * A005504 Number of unrooted triangulations of a disk with 2 internal nodes and n+3 nodes on the boundary.
 * @author Gregory Morse
 */
public class A005504 extends A005500 {

  /** Construct the sequence. */
  public A005504() {
    super(-1, 2, new A005509());
  }
}

package irvine.oeis.a006;

/**
 * A006439 Number of tree-rooted toroidal maps with 2 faces and n vertices and without separating loops.
 * @author Gregory Morse
 */
public class A006439 extends A006435 {

  /** Construct the sequence. */
  public A006439() {
    super(1, 2, YRING.x());
  }
}

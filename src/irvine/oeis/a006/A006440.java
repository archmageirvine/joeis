package irvine.oeis.a006;

/**
 * A006440 Number of tree-rooted toroidal maps with 3 faces and n vertices and without separating loops.
 * @author Gregory Morse
 */
public class A006440 extends A006435 {

  /** Construct the sequence. */
  public A006440() {
    super(1, 3, YRING.x());
  }
}

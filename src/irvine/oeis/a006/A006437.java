package irvine.oeis.a006;

/**
 * A006437 Number of tree-rooted toroidal maps with 3 faces and n vertices and without isthmuses.
 * @author Gregory Morse
 */
public class A006437 extends A006435 {

  /** Construct the sequence. */
  public A006437() {
    super(1, 3, YRING.one());
  }
}

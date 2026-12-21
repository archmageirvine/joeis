package irvine.oeis.a141;

/**
 * A141738 List of the 0's and 1's digits of triangle A141728 along a boustrophedon path. Second case: see example below.
 * @author Gregory Morse
 */
public class A141738 extends A141727 {

  /** Construct the sequence. */
  public A141738() {
    super(1, new A141734(), true, true);
  }
}

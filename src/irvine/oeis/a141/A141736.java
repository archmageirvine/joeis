package irvine.oeis.a141;

/**
 * A141736 List of the 0's and 1's digits of triangle A141727 along a boustrophedon path. Second case: see example below.
 * @author Gregory Morse
 */
public class A141736 extends A141727 {

  /** Construct the sequence. */
  public A141736() {
    super(1, new A141733(), true, true);
  }
}

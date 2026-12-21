package irvine.oeis.a141;

/**
 * A141735 List of the 0's and 1's digits of triangle A141727 along a boustrophedon path. First case: see example below.
 * @author Gregory Morse
 */
public class A141735 extends A141727 {

  /** Construct the sequence. */
  public A141735() {
    super(1, new A141733(), true, false);
  }
}

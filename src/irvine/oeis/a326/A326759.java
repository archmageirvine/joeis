package irvine.oeis.a326;

/**
 * A326759 a(n) is the Z-coordinate of the n-th nonattacking queen placed by greedy algorithm on N^3 (as described in A326757).
 * in A326757).
 * @author Gregory Morse
 */
public class A326759 extends CubeZeroLocations {

  /** Construct the sequence. */
  public A326759() {
    super(Mode.Z_COORDINATE);
  }
}

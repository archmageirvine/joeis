package irvine.oeis.a163;

/**
 * A163543 The relative direction (0=straight ahead, 1=turn right, 2=turn left) taken by the type I Hilbert's Hamiltonian walk A163359 at the step n.
 * @author Gregory Morse
 */
public class A163543 extends A163536 {

  /** Construct the sequence. */
  public A163543() {
    super(new A163541());
  }
}
